package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareLinkedin: ImageVector
    get() {
        if (_SquareLinkedin != null) {
            return _SquareLinkedin!!
        }
        _SquareLinkedin = ImageVector.Builder(
            name = "SquareLinkedin",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(5f, 170.2f)
                lineToRelative(66.5f, 0f)
                lineToRelative(0f, 213.8f)
                lineToRelative(-66.5f, 0f)
                lineToRelative(0f, -213.8f)
                close()
                moveToRelative(71.7f, -67.7f)
                arcToRelative(38.5f, 38.5f, 0f, true, true, -77f, 0f)
                arcToRelative(38.5f, 38.5f, 0f, true, true, 77f, 0f)
                close()
                moveTo(317.9f, 416f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -24.8f, -0.5f, -56.7f, -34.5f, -56.7f)
                curveToRelative(-34.6f, 0f, -39.9f, 27f, -39.9f, 54.9f)
                lineToRelative(0f, 105.8f)
                lineToRelative(-66.4f, 0f)
                lineToRelative(0f, -213.8f)
                lineToRelative(63.7f, 0f)
                lineToRelative(0f, 29.2f)
                lineToRelative(0.9f, 0f)
                curveToRelative(8.9f, -16.8f, 30.6f, -34.5f, 62.9f, -34.5f)
                curveToRelative(67.2f, 0f, 79.7f, 44.3f, 79.7f, 101.9f)
                lineToRelative(0f, 117.2f)
                lineToRelative(-66.4f, 0f)
                close()
            }
        }.build()
        return _SquareLinkedin!!
    }

@Suppress("ObjectPropertyName")
private var _SquareLinkedin: ImageVector? = null
