package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DoNotTouch: ImageVector
    get() {
        if (_DoNotTouch != null) {
            return _DoNotTouch!!
        }
        _DoNotTouch = ImageVector.Builder(
            name = "DoNotTouch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18f, 15.17f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2.17f)
                lineTo(18f, 15.17f)
                close()
                moveToRelative(-9f, -3.34f)
                lineToRelative(8.14f, 8.14f)
                curveToRelative(-0.05f, 0.01f, -0.09f, 0.03f, -0.14f, 0.03f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.39f, 0f, -0.64f, -0.23f, -0.75f, -0.36f)
                lineTo(6.87f, 16f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(7f, 9.83f)
                verticalLineToRelative(4.3f)
                lineToRelative(-2.6f, -1.48f)
                curveToRelative(-0.17f, -0.09f, -0.34f, -0.14f, -0.54f, -0.14f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.09f, -0.7f, 0.26f)
                lineTo(2f, 13.88f)
                lineToRelative(6.8f, 7.18f)
                curveToRelative(0.57f, 0.6f, 1.35f, 0.94f, 2.18f, 0.94f)
                horizontalLineTo(17f)
                curveToRelative(0.62f, 0f, 1.18f, -0.19f, 1.66f, -0.52f)
                lineToRelative(1.12f, 1.12f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(17f, 20f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.39f, 0f, -0.64f, -0.23f, -0.75f, -0.36f)
                lineTo(6.87f, 16f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4.17f)
                lineToRelative(8.14f, 8.14f)
                curveToRelative(-0.05f, 0.01f, -0.09f, 0.03f, -0.14f, 0.03f)
                close()
                moveToRelative(-3.17f, -9f)
                horizontalLineTo(14f)
                verticalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(11.92f)
                lineToRelative(-2f, -2f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2.17f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(-0.83f, -0.83f)
                verticalLineTo(2.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(5.42f)
                lineToRelative(2.5f, 2.5f)
                close()
                moveToRelative(-3.5f, -3.5f)
                verticalLineTo(4.25f)
                curveTo(9.5f, 3.56f, 8.94f, 3f, 8.25f, 3f)
                curveToRelative(-0.67f, 0f, -1.2f, 0.53f, -1.24f, 1.18f)
                lineTo(9.5f, 6.67f)
                close()
            }
        }.build()
        return _DoNotTouch!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotTouch: ImageVector? = null
