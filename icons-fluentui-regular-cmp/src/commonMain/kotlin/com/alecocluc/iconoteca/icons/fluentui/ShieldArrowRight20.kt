package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldArrowRight20: ImageVector
    get() {
        if (_ShieldArrowRight20 != null) {
            return _ShieldArrowRight20!!
        }
        _ShieldArrowRight20 = ImageVector.Builder(
            name = "ShieldArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.72f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0f)
                curveToRelative(1.94f, 1.3f, 4.03f, 2.1f, 6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(4.6f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(5.44f)
                arcToRelative(15.97f, 15.97f, 0f, false, true, -5.6f, -2.08f)
                lineTo(10f, 3.1f)
                lineToRelative(-0.4f, 0.25f)
                arcTo(15.97f, 15.97f, 0f, false, true, 4f, 5.43f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 3.24f, 1.8f, 5.64f, 5.48f, 7.25f)
                curveToRelative(0.2f, 0.43f, 0.44f, 0.84f, 0.74f, 1.2f)
                lineToRelative(-0.04f, 0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                curveTo(5.31f, 16.23f, 3f, 13.39f, 3f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, 6.3f, -2.42f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-4.15f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(15.29f, 15f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _ShieldArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldArrowRight20: ImageVector? = null
