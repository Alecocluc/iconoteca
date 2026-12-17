package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetAdd20: ImageVector
    get() {
        if (_TargetAdd20 != null) {
            return _TargetAdd20!!
        }
        _TargetAdd20 = ImageVector.Builder(
            name = "TargetAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 10f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 5.86f, 6.47f)
                curveToRelative(0.22f, 0.55f, 0.52f, 1.07f, 0.9f, 1.52f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, true, true, 7.99f, -7.74f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.53f, -0.89f)
                arcTo(6.5f, 6.5f, 0f, false, false, 3.5f, 10f)
                close()
                moveToRelative(5.61f, 3.39f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 4.27f, -4.28f)
                arcToRelative(5.52f, 5.52f, 0f, false, true, 1.52f, -0.1f)
                arcToRelative(5f, 5f, 0f, true, false, -5.89f, 5.9f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, 0.1f, -1.52f)
                close()
                moveToRelative(0.78f, -1.9f)
                curveToRelative(0.42f, -0.63f, 0.97f, -1.18f, 1.6f, -1.6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.6f, 1.6f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(0f, -7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TargetAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TargetAdd20: ImageVector? = null
