package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NearMeDisabled: ImageVector
    get() {
        if (_NearMeDisabled != null) {
            return _NearMeDisabled!!
        }
        _NearMeDisabled = ImageVector.Builder(
            name = "NearMeDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(16.1f, 10.44f)
                lineToRelative(1.5f, -4.05f)
                lineToRelative(-4.05f, 1.5f)
                lineToRelative(2.55f, 2.55f)
                close()
                moveToRelative(-1.53f, 4.13f)
                lineTo(9.43f, 9.43f)
                lineToRelative(-2.71f, 1.01f)
                lineToRelative(4.89f, 1.95f)
                lineToRelative(1.95f, 4.89f)
                lineToRelative(1.01f, -2.71f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.34f)
                lineTo(21f, 3f)
                lineToRelative(-3.34f, 9f)
                lineToRelative(-1.56f, -1.56f)
                lineToRelative(1.5f, -4.05f)
                lineToRelative(-4.05f, 1.5f)
                lineTo(12f, 6.34f)
                close()
                moveToRelative(9.19f, 14.85f)
                lineToRelative(-5.07f, -5.07f)
                lineTo(14.31f, 21f)
                horizontalLineTo(12.9f)
                lineToRelative(-2.83f, -7.07f)
                lineTo(3f, 11.1f)
                verticalLineTo(9.69f)
                lineToRelative(4.88f, -1.81f)
                lineToRelative(-5.07f, -5.07f)
                lineTo(4.22f, 1.4f)
                lineTo(22.6f, 19.78f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveToRelative(-6.62f, -6.62f)
                lineTo(9.43f, 9.43f)
                lineToRelative(-2.71f, 1.01f)
                lineToRelative(4.89f, 1.95f)
                lineToRelative(1.95f, 4.89f)
                lineToRelative(1.01f, -2.71f)
                close()
            }
        }.build()
        return _NearMeDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _NearMeDisabled: ImageVector? = null
