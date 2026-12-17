package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneVerticalScroll24: ImageVector
    get() {
        if (_PhoneVerticalScroll24 != null) {
            return _PhoneVerticalScroll24!!
        }
        _PhoneVerticalScroll24 = ImageVector.Builder(
            name = "PhoneVerticalScroll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 2f)
                curveTo(16.99f, 2f, 18f, 3f, 18f, 4.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 22f, 6f, 21f, 6f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(6f, 3.01f, 7f, 2f, 8.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-2.04f, 11.47f)
                lineTo(12f, 15.22f)
                lineToRelative(-1.72f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.07f, 1.06f)
                lineToRelative(2.25f, 2.3f)
                curveToRelative(0.3f, 0.3f, 0.78f, 0.3f, 1.08f, 0f)
                lineToRelative(2.25f, -2.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.08f, -1.05f)
                close()
                moveToRelative(1.08f, -3.95f)
                lineToRelative(-2.25f, -2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -0.07f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-2.25f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.99f, 1.12f)
                lineToRelative(0.08f, -0.07f)
                lineTo(12f, 8.82f)
                lineToRelative(1.71f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.15f, -0.96f)
                lineToRelative(-0.07f, -0.09f)
                lineToRelative(-2.25f, -2.3f)
                lineToRelative(2.25f, 2.3f)
                close()
            }
        }.build()
        return _PhoneVerticalScroll24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneVerticalScroll24: ImageVector? = null
