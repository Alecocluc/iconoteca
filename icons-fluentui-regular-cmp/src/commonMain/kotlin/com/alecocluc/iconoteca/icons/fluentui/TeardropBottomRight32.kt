package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TeardropBottomRight32: ImageVector
    get() {
        if (_TeardropBottomRight32 != null) {
            return _TeardropBottomRight32!!
        }
        _TeardropBottomRight32 = ImageVector.Builder(
            name = "TeardropBottomRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                verticalLineToRelative(10.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(16f)
                arcTo(14f, 14f, 0f, false, true, 2f, 16f)
                close()
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                horizontalLineToRelative(10.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(16f)
                arcTo(12f, 12f, 0f, false, false, 16f, 4f)
                close()
            }
        }.build()
        return _TeardropBottomRight32!!
    }

@Suppress("ObjectPropertyName")
private var _TeardropBottomRight32: ImageVector? = null
