package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stethoscope20: ImageVector
    get() {
        if (_Stethoscope20 != null) {
            return _Stethoscope20!!
        }
        _Stethoscope20 = ImageVector.Builder(
            name = "Stethoscope20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.75f, 4.44f)
                verticalLineToRelative(1.06f)
                arcToRelative(5.25f, 5.25f, 0f, true, false, 10.5f, 0f)
                verticalLineToRelative(-1.1f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(1.1f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -7.5f, 0f)
                verticalLineToRelative(-1.06f)
                arcTo(4.5f, 4.5f, 0f, false, false, 11f, 7.75f)
                verticalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(4.25f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(15.5f, 8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Stethoscope20!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope20: ImageVector? = null
