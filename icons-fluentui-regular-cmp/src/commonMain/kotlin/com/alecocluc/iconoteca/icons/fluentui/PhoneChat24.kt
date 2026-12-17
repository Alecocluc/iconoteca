package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneChat24: ImageVector
    get() {
        if (_PhoneChat24 != null) {
            return _PhoneChat24!!
        }
        _PhoneChat24 = ImageVector.Builder(
            name = "PhoneChat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.25f)
                curveTo(18f, 3.01f, 17f, 2f, 15.75f, 2f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 2f, 6f, 3f, 6f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(6f, 20.99f, 7f, 22f, 8.25f, 22f)
                horizontalLineToRelative(2.84f)
                lineToRelative(0.45f, -1.5f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.83f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, 1.5f, -0.06f)
                verticalLineTo(4.25f)
                close()
                moveToRelative(3f, 9f)
                arcTo(5.48f, 5.48f, 0f, false, false, 17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.81f, 8.17f)
                lineToRelative(-0.67f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.62f)
                lineToRelative(2.18f, -0.67f)
                arcTo(5.5f, 5.5f, 0f, false, false, 21f, 13.25f)
                close()
                moveTo(15.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _PhoneChat24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneChat24: ImageVector? = null
