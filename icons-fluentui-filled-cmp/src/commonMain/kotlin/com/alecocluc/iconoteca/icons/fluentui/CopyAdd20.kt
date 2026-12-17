package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CopyAdd20: ImageVector
    get() {
        if (_CopyAdd20 != null) {
            return _CopyAdd20!!
        }
        _CopyAdd20 = ImageVector.Builder(
            name = "CopyAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(7f, 11.5f)
                curveToRelative(0f, 1.4f, 0.82f, 2.6f, 2f, 3.16f)
                curveToRelative(0.03f, 0.84f, 0.24f, 1.63f, 0.6f, 2.34f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 6f)
                horizontalLineTo(7f)
                verticalLineToRelative(5.5f)
                close()
                moveToRelative(7.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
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
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, -9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(4.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.92f, 3.96f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 11.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 3f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _CopyAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _CopyAdd20: ImageVector? = null
