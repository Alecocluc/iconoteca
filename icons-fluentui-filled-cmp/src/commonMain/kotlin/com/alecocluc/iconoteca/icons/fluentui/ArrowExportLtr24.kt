package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExportLtr24: ImageVector
    get() {
        if (_ArrowExportLtr24 != null) {
            return _ArrowExportLtr24!!
        }
        _ArrowExportLtr24 = ImageVector.Builder(
            name = "ArrowExportLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 4.5f)
                curveToRelative(0.38f, 0f, 0.7f, 0.29f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(15.21f, 6.4f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.09f, 0.1f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, -1.32f)
                lineToRelative(0.1f, -0.1f)
                lineTo(18.57f, 13f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineToRelative(12.7f)
                lineTo(15.3f, 7.7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.31f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(-0.08f, 0.1f)
                close()
            }
        }.build()
        return _ArrowExportLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportLtr24: ImageVector? = null
