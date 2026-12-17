package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDownSplit24: ImageVector
    get() {
        if (_ArrowCircleDownSplit24 != null) {
            return _ArrowCircleDownSplit24!!
        }
        _ArrowCircleDownSplit24 = ImageVector.Builder(
            name = "ArrowCircleDownSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 14f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.07f)
                lineToRelative(-0.44f, 0.44f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3.94f)
                lineToRelative(-0.51f, -0.44f)
                lineToRelative(-0.09f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, 1.13f)
                lineToRelative(1.79f, 1.72f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineToRelative(1.72f, -1.72f)
                lineToRelative(0.07f, -0.08f)
                curveToRelative(0.22f, -0.3f, 0.2f, -0.72f, -0.07f, -0.98f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.07f)
                lineToRelative(-0.44f, 0.44f)
                verticalLineToRelative(-4.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.64f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(5.65f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12f, 5f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineToRelative(4.69f)
                lineTo(7.56f, 14f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
                lineToRelative(1.72f, 1.72f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineTo(11f, 15.06f)
                lineToRelative(0.07f, -0.09f)
                curveToRelative(0.22f, -0.29f, 0.2f, -0.7f, -0.07f, -0.97f)
                close()
                moveToRelative(-9f, -2f)
                arcToRelative(10f, 10f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                close()
                moveToRelative(18.5f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleDownSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownSplit24: ImageVector? = null
