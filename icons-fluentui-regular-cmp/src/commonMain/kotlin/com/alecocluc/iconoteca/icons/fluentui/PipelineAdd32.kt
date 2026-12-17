package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PipelineAdd32: ImageVector
    get() {
        if (_PipelineAdd32 != null) {
            return _PipelineAdd32!!
        }
        _PipelineAdd32 = ImageVector.Builder(
            name = "PipelineAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 9f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(8.34f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -2f, -1.82f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(5.51f)
                arcToRelative(8.95f, 8.95f, 0f, false, false, -2f, -0.46f)
                verticalLineTo(11f)
                horizontalLineTo(8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(6.22f)
                arcToRelative(9.03f, 9.03f, 0f, false, false, -0.22f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(17f, 21.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(23.5f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _PipelineAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PipelineAdd32: ImageVector? = null
