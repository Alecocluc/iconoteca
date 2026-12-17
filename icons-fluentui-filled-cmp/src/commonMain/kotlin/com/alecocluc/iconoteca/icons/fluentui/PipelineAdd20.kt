package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PipelineAdd20: ImageVector
    get() {
        if (_PipelineAdd20 != null) {
            return _PipelineAdd20!!
        }
        _PipelineAdd20 = ImageVector.Builder(
            name = "PipelineAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(12f, 3.52f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.02f, 14f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.02f)
                close()
                moveToRelative(1f, -3.52f)
                verticalLineToRelative(3.52f)
                curveToRelative(1.13f, 0.1f, 2.17f, 0.55f, 3f, 1.24f)
                verticalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(4f, 9f)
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
            }
        }.build()
        return _PipelineAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _PipelineAdd20: ImageVector? = null
