package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clover24: ImageVector
    get() {
        if (_Clover24 != null) {
            return _Clover24!!
        }
        _Clover24 = ImageVector.Builder(
            name = "Clover24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 2f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, 9.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4f)
                arcTo(4.75f, 4.75f, 0f, false, false, 6.75f, 2f)
                close()
                moveToRelative(0f, 20f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 0f, -9.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4f)
                arcTo(4.75f, 4.75f, 0f, false, true, 6.75f, 22f)
                close()
                moveToRelative(10.5f, -20f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 0f, 9.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-4f)
                arcTo(4.75f, 4.75f, 0f, false, true, 17.25f, 2f)
                close()
                moveToRelative(0f, 20f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 0f, -9.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4f)
                arcTo(4.75f, 4.75f, 0f, false, false, 17.25f, 22f)
                close()
            }
        }.build()
        return _Clover24!!
    }

@Suppress("ObjectPropertyName")
private var _Clover24: ImageVector? = null
