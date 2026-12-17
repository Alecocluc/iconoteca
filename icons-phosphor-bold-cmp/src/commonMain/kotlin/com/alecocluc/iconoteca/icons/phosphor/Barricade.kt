package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Barricade: ImageVector
    get() {
        if (_Barricade != null) {
            return _Barricade!!
        }
        _Barricade = ImageVector.Builder(
            name = "Barricade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 60f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(52f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(180f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(172f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 224f, 60f)
                close()
                moveToRelative(-4f, 59f)
                lineTo(185f, 84f)
                horizontalLineToRelative(35f)
                close()
                moveToRelative(-43f, 29f)
                lineTo(113f, 84f)
                horizontalLineTo(151f)
                lineToRelative(64f, 64f)
                close()
                moveToRelative(-72f, 0f)
                lineTo(41f, 84f)
                horizontalLineTo(79f)
                lineToRelative(64f, 64f)
                close()
                moveTo(36f, 113f)
                lineToRelative(35f, 35f)
                horizontalLineTo(36f)
                close()
            }
        }.build()
        return _Barricade!!
    }

@Suppress("ObjectPropertyName")
private var _Barricade: ImageVector? = null
