package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TeardropBottomRight24: ImageVector
    get() {
        if (_TeardropBottomRight24 != null) {
            return _TeardropBottomRight24!!
        }
        _TeardropBottomRight24 = ImageVector.Builder(
            name = "TeardropBottomRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(12f)
                arcTo(10f, 10f, 0f, false, true, 2f, 12f)
                close()
                moveToRelative(10f, -8.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(12f)
                curveToRelative(0f, -4.7f, -3.8f, -8.5f, -8.5f, -8.5f)
                close()
            }
        }.build()
        return _TeardropBottomRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TeardropBottomRight24: ImageVector? = null
