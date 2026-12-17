package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectAllOn24: ImageVector
    get() {
        if (_SelectAllOn24 != null) {
            return _SelectAllOn24!!
        }
        _SelectAllOn24 = ImageVector.Builder(
            name = "SelectAllOn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(9.5f)
                curveTo(17.55f, 3f, 19f, 4.46f, 19f, 6.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 15.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(12.28f, 2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(10f, 12.19f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(4.75f, -4.75f)
                close()
                moveTo(6.5f, 20f)
                curveToRelative(0.58f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(2.9f, 0f, 5.26f, -2.35f, 5.26f, -5.25f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.16f, -0.6f, -2.17f, -1.5f, -2.75f)
                verticalLineToRelative(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16.25f, 20f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _SelectAllOn24!!
    }

@Suppress("ObjectPropertyName")
private var _SelectAllOn24: ImageVector? = null
