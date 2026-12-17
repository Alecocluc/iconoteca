package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetAdd20: ImageVector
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
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(-5.1f, -1f)
                curveToRelative(0.41f, -0.64f, 0.96f, -1.19f, 1.6f, -1.6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.6f, 1.6f)
                close()
                moveToRelative(-0.87f, 2.38f)
                arcToRelative(4f, 4f, 0f, true, true, 4.85f, -4.85f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, 1.02f, -0.02f)
                arcToRelative(5f, 5f, 0f, true, false, -5.89f, 5.9f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, 0.02f, -1.03f)
                close()
                moveToRelative(0.56f, 3.1f)
                arcTo(7f, 7f, 0f, true, true, 17f, 9.6f)
                curveToRelative(0.36f, 0.19f, 0.7f, 0.4f, 1f, 0.66f)
                lineTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -7.75f, 8f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.66f, -1.01f)
                close()
            }
        }.build()
        return _TargetAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TargetAdd20: ImageVector? = null
