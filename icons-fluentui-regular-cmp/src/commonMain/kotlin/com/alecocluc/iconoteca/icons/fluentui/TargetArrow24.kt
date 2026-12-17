package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetArrow24: ImageVector
    get() {
        if (_TargetArrow24 != null) {
            return _TargetArrow24!!
        }
        _TargetArrow24 = ImageVector.Builder(
            name = "TargetArrow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(1.2f, 0f, 2.36f, 0.21f, 3.42f, 0.6f)
                lineToRelative(-1.19f, 1.2f)
                arcToRelative(8.51f, 8.51f, 0f, true, false, 5.97f, 5.97f)
                lineToRelative(1.2f, -1.2f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(0.52f, 0f, 1.02f, 0.07f, 1.5f, 0.19f)
                verticalLineToRelative(1.57f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 2.74f, 2.74f)
                horizontalLineToRelative(1.57f)
                arcTo(6.01f, 6.01f, 0f, true, true, 12f, 6f)
                close()
                moveToRelative(2f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -1.22f, -1.84f)
                lineToRelative(1.72f, -1.72f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.2f, 0.08f, -0.39f, 0.22f, -0.53f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, 0.53f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, 1.28f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, 0.22f)
                horizontalLineToRelative(-3.19f)
                lineToRelative(-1.72f, 1.72f)
                curveToRelative(0.1f, 0.24f, 0.16f, 0.5f, 0.16f, 0.78f)
                close()
                moveToRelative(4.44f, -4f)
                lineToRelative(1f, -1f)
                horizontalLineToRelative(-1.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.56f)
                lineToRelative(-1f, 1f)
                verticalLineToRelative(2.38f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.06f, 0.06f)
                horizontalLineToRelative(2.38f)
                close()
            }
        }.build()
        return _TargetArrow24!!
    }

@Suppress("ObjectPropertyName")
private var _TargetArrow24: ImageVector? = null
