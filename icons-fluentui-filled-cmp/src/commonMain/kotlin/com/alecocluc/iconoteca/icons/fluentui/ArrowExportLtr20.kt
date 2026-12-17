package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExportLtr20: ImageVector
    get() {
        if (_ArrowExportLtr20 != null) {
            return _ArrowExportLtr20!!
        }
        _ArrowExportLtr20 = ImageVector.Builder(
            name = "ArrowExportLtr20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(5f, 10f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.19f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(4f, 4f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0.15f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.15f, 0.84f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.72f, -2.72f)
                horizontalLineTo(5.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 10f)
                close()
            }
        }.build()
        return _ArrowExportLtr20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportLtr20: ImageVector? = null
