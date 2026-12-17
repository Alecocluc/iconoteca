package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Badge24: ImageVector
    get() {
        if (_Badge24 != null) {
            return _Badge24!!
        }
        _Badge24 = ImageVector.Builder(
            name = "Badge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5f, 3.16f)
                verticalLineToRelative(10.59f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(10.59f)
                curveToRelative(-0.22f, 0.46f, -0.34f, 0.96f, -0.34f, 1.5f)
                close()
                moveTo(19.5f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _Badge24!!
    }

@Suppress("ObjectPropertyName")
private var _Badge24: ImageVector? = null
