package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContractDownLeft28: ImageVector
    get() {
        if (_ContractDownLeft28 != null) {
            return _ContractDownLeft28!!
        }
        _ContractDownLeft28 = ImageVector.Builder(
            name = "ContractDownLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 21.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14f, 16.75f)
                verticalLineToRelative(6.75f)
                horizontalLineToRelative(7.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(-0.75f, -9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(6.69f)
                lineToRelative(7.22f, -7.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-7.22f, 7.22f)
                horizontalLineToRelative(6.69f)
                close()
            }
        }.build()
        return _ContractDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ContractDownLeft28: ImageVector? = null
