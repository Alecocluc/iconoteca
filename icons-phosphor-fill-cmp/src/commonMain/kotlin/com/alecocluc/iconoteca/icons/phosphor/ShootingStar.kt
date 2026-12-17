package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShootingStar: ImageVector
    get() {
        if (_ShootingStar != null) {
            return _ShootingStar!!
        }
        _ShootingStar = ImageVector.Builder(
            name = "ShootingStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.39f, 84.07f)
                lineToRelative(-28.15f, 24f)
                lineToRelative(8.43f, 35.73f)
                arcToRelative(13.09f, 13.09f, 0f, false, true, -5f, 13.58f)
                arcToRelative(13.25f, 13.25f, 0f, false, true, -14.63f, 0.7f)
                lineToRelative(-32f, -19f)
                lineToRelative(-32f, 19f)
                arcToRelative(13.25f, 13.25f, 0f, false, true, -14.63f, -0.7f)
                arcToRelative(13.1f, 13.1f, 0f, false, true, -5f, -13.58f)
                lineToRelative(8.43f, -35.73f)
                lineToRelative(-28.16f, -24f)
                arcTo(13.13f, 13.13f, 0f, false, true, 100.1f, 61f)
                lineToRelative(37.23f, -3.15f)
                lineTo(151.85f, 24f)
                arcToRelative(13.24f, 13.24f, 0f, false, true, 24.31f, 0f)
                lineToRelative(14.52f, 33.87f)
                lineTo(227.9f, 61f)
                arcToRelative(13.12f, 13.12f, 0f, false, true, 7.49f, 23.06f)
                close()
                moveTo(85.66f, 114.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 85.66f, 114.34f)
                close()
                moveToRelative(16f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 101.66f, 170.34f)
                close()
                moveToRelative(60.69f, 0f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(56f, -56f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, -11.32f)
                close()
            }
        }.build()
        return _ShootingStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShootingStar: ImageVector? = null
