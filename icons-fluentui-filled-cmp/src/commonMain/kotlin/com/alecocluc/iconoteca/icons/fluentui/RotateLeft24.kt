package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RotateLeft24: ImageVector
    get() {
        if (_RotateLeft24 != null) {
            return _RotateLeft24!!
        }
        _RotateLeft24 = ImageVector.Builder(
            name = "RotateLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(2.49f, 0f, 4.5f, -1.57f, 4.5f, -3.5f)
                curveToRelative(0f, -1.87f, -1.9f, -3.4f, -4.28f, -3.5f)
                horizontalLineTo(8.06f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3f, -3f)
                lineToRelative(0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, 1.13f)
                lineTo(8.06f, 5f)
                horizontalLineTo(15f)
                curveToRelative(3.31f, 0f, 6f, 2.24f, 6f, 5f)
                reflectiveCurveToRelative(-2.69f, 5f, -6f, 5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(-11f, -4.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(16.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, -0.93f)
                lineTo(3.75f, 10.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.25f, -0.06f)
                close()
            }
        }.build()
        return _RotateLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _RotateLeft24: ImageVector? = null
