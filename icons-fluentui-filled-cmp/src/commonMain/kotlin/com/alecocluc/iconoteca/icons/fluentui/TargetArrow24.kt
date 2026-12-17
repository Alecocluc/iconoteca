package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetArrow24: ImageVector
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
                moveTo(21.78f, 6.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.53f, -1.28f)
                horizontalLineTo(18.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, -0.53f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                verticalLineToRelative(2.84f)
                lineToRelative(-1.98f, 1.98f)
                arcToRelative(2f, 2f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(1.98f, -1.98f)
                horizontalLineToRelative(2.84f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(2.5f, -2.5f)
                close()
                moveTo(12f, 2f)
                curveToRelative(1.2f, 0f, 2.36f, 0.21f, 3.42f, 0.6f)
                lineToRelative(-1.4f, 1.41f)
                lineToRelative(-0.18f, 0.2f)
                arcTo(8.02f, 8.02f, 0f, false, false, 4f, 12f)
                arcToRelative(8f, 8f, 0f, true, false, 15.79f, -1.84f)
                lineToRelative(0.2f, -0.17f)
                lineToRelative(1.4f, -1.41f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(0.52f, 0f, 1.02f, 0.07f, 1.5f, 0.19f)
                verticalLineToRelative(1.48f)
                lineToRelative(-0.41f, 0.42f)
                lineToRelative(-0.05f, 0.05f)
                arcToRelative(4f, 4f, 0f, true, false, 2.82f, 2.82f)
                lineToRelative(0.05f, -0.05f)
                lineToRelative(0.42f, -0.41f)
                horizontalLineToRelative(1.48f)
                arcTo(6.01f, 6.01f, 0f, true, true, 12f, 6f)
                close()
            }
        }.build()
        return _TargetArrow24!!
    }

@Suppress("ObjectPropertyName")
private var _TargetArrow24: ImageVector? = null
