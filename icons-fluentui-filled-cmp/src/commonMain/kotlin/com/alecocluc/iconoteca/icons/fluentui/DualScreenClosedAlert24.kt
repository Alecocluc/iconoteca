package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenClosedAlert24: ImageVector
    get() {
        if (_DualScreenClosedAlert24 != null) {
            return _DualScreenClosedAlert24!!
        }
        _DualScreenClosedAlert24 = ImageVector.Builder(
            name = "DualScreenClosedAlert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 2f)
                arcToRelative(4.01f, 4.01f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(2.52f)
                lineToRelative(1.38f, 1.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, 0.82f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.82f)
                lineToRelative(1.38f, -1.66f)
                verticalLineTo(6f)
                arcToRelative(4.01f, 4.01f, 0f, false, true, 4f, -4f)
                close()
                moveTo(5.75f, 5f)
                horizontalLineToRelative(5.85f)
                curveToRelative(-0.06f, 0.33f, -0.1f, 0.66f, -0.1f, 1f)
                verticalLineToRelative(2.16f)
                lineToRelative(-1.15f, 1.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 12f)
                horizontalLineToRelative(2.17f)
                arcTo(3f, 3f, 0f, false, false, 17f, 13.96f)
                verticalLineToRelative(4.79f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(9.75f, 7.73f)
                curveToRelative(-0.3f, -0.17f, -0.55f, -0.43f, -0.72f, -0.73f)
                horizontalLineToRelative(3.44f)
                arcToRelative(1.98f, 1.98f, 0f, false, true, -2.72f, 0.73f)
                close()
            }
        }.build()
        return _DualScreenClosedAlert24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenClosedAlert24: ImageVector? = null
