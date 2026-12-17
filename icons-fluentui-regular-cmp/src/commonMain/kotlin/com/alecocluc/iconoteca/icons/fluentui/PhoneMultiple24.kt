package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneMultiple24: ImageVector
    get() {
        if (_PhoneMultiple24 != null) {
            return _PhoneMultiple24!!
        }
        _PhoneMultiple24 = ImageVector.Builder(
            name = "PhoneMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(8.25f, 2f)
                curveTo(7.01f, 2f, 6f, 3f, 6f, 4.25f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-13f)
                curveTo(16f, 3.01f, 15f, 2f, 13.75f, 2f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(7.5f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-13f)
                close()
                moveTo(10.75f, 22f)
                curveToRelative(-0.98f, 0f, -1.81f, -0.63f, -2.12f, -1.5f)
                horizontalLineToRelative(5.62f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17f, 17.75f)
                verticalLineTo(4.63f)
                curveToRelative(0.87f, 0.3f, 1.5f, 1.14f, 1.5f, 2.12f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PhoneMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneMultiple24: ImageVector? = null
