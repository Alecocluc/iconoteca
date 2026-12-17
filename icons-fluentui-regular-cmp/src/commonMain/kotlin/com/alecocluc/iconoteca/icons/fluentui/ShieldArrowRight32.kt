package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldArrowRight32: ImageVector
    get() {
        if (_ShieldArrowRight32 != null) {
            return _ShieldArrowRight32!!
        }
        _ShieldArrowRight32 = ImageVector.Builder(
            name = "ShieldArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.45f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, false, 28.1f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 1f)
                verticalLineToRelative(8.79f)
                curveToRelative(-0.6f, -0.54f, -1.27f, -1f, -2f, -1.35f)
                verticalLineTo(8.39f)
                arcToRelative(27.2f, 27.2f, 0f, false, true, -11f, -4.2f)
                arcTo(27.2f, 27.2f, 0f, false, true, 5f, 8.4f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.12f, 1.71f, 5.92f, 4.06f, 8.08f)
                arcToRelative(16.92f, 16.92f, 0f, false, false, 6.33f, 3.72f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, 1.67f, 1.96f)
                curveToRelative(-0.3f, 0.08f, -0.6f, 0.15f, -0.88f, 0.2f)
                lineTo(16f, 30f)
                lineToRelative(-0.18f, -0.04f)
                curveToRelative(-2.38f, -0.44f, -5.55f, -2.04f, -8.12f, -4.41f)
                curveTo(5.12f, 23.17f, 3f, 19.88f, 3f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -1f)
                curveToRelative(4.79f, -0.47f, 8.63f, -2.39f, 11.55f, -4.33f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-5.5f, 7.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4f, -4f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(25.94f, 22f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ShieldArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldArrowRight32: ImageVector? = null
