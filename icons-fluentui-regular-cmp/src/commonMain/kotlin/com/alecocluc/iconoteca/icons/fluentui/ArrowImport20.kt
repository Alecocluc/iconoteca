package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowImport20: ImageVector
    get() {
        if (_ArrowImport20 != null) {
            return _ArrowImport20!!
        }
        _ArrowImport20 = ImageVector.Builder(
            name = "ArrowImport20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(2f, 10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(10.8f)
                lineToRelative(-3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(4f, 4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 15f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3.14f, -3.15f)
                horizontalLineTo(2.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 10f)
                close()
            }
        }.build()
        return _ArrowImport20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowImport20: ImageVector? = null
