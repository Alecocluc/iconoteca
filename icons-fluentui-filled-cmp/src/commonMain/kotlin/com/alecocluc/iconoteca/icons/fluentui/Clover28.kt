package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clover28: ImageVector
    get() {
        if (_Clover28 != null) {
            return _Clover28!!
        }
        _Clover28 = ImageVector.Builder(
            name = "Clover28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 2f)
                arcToRelative(5.75f, 5.75f, 0f, true, false, 0f, 11.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 7.75f, 2f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 0f, -11.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 7.75f, 26f)
                close()
                moveToRelative(12.5f, -24f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 0f, 11.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 20.25f, 2f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 0f, -11.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 20.25f, 26f)
                close()
            }
        }.build()
        return _Clover28!!
    }

@Suppress("ObjectPropertyName")
private var _Clover28: ImageVector? = null
