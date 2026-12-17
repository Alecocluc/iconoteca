package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stethoscope24: ImageVector
    get() {
        if (_Stethoscope24 != null) {
            return _Stethoscope24!!
        }
        _Stethoscope24 = ImageVector.Builder(
            name = "Stethoscope24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(9f)
                arcToRelative(6f, 6f, 0f, false, false, 5.25f, 5.95f)
                verticalLineToRelative(0.8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-0.84f)
                arcToRelative(3f, 3f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.84f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                verticalLineToRelative(-0.8f)
                arcTo(6f, 6f, 0f, false, false, 14f, 9f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(15.75f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Stethoscope24!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope24: ImageVector? = null
