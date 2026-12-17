package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowNewRotate18048: ImageVector
    get() {
        if (_WindowNewRotate18048 != null) {
            return _WindowNewRotate18048!!
        }
        _WindowNewRotate18048 = ImageVector.Builder(
            name = "WindowNewRotate18048",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 42f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-18.5f)
                curveToRelative(0f, -3.06f, 2.2f, -5.6f, 5.1f, -6.14f)
                arcTo(6.25f, 6.25f, 0f, false, true, 17.26f, 6f)
                horizontalLineToRelative(14.5f)
                curveTo(37.41f, 6f, 42f, 10.59f, 42f, 16.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 3.06f, -2.2f, 5.6f, -5.1f, 6.14f)
                arcTo(6.25f, 6.25f, 0f, false, true, 30.74f, 42f)
                horizontalLineToRelative(-18.5f)
                close()
                moveTo(37f, 34.29f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 2.5f, -3.54f)
                verticalLineToRelative(-14.5f)
                arcToRelative(7.75f, 7.75f, 0f, false, false, -7.75f, -7.75f)
                horizontalLineToRelative(-14.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.54f, 2.5f)
                horizontalLineToRelative(17.04f)
                curveTo(34.2f, 11f, 37f, 13.8f, 37f, 17.25f)
                verticalLineToRelative(17.04f)
                close()
                moveTo(24.75f, 34f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-6.48f)
                lineToRelative(10.36f, -10.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(16.5f, 29.73f)
                verticalLineToRelative(-6.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _WindowNewRotate18048!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNewRotate18048: ImageVector? = null
