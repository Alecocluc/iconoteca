package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowExportUp16: ImageVector
    get() {
        if (_ArrowExportUp16 != null) {
            return _ArrowExportUp16!!
        }
        _ArrowExportUp16 = ImageVector.Builder(
            name = "ArrowExportUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(1.15f, -9.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.5f, 2.71f)
                verticalLineToRelative(8.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(2.7f)
                lineTo(4.85f, 5.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowExportUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportUp16: ImageVector? = null
