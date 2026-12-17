package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bench24: ImageVector
    get() {
        if (_Bench24 != null) {
            return _Bench24!!
        }
        _Bench24 = ImageVector.Builder(
            name = "Bench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 6.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(18f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveTo(3f, 13f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(17f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _Bench24!!
    }

@Suppress("ObjectPropertyName")
private var _Bench24: ImageVector? = null
