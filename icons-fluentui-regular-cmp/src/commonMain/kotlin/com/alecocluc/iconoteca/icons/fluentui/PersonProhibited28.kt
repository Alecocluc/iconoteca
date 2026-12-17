package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonProhibited28: ImageVector
    get() {
        if (_PersonProhibited28 != null) {
            return _PersonProhibited28!!
        }
        _PersonProhibited28 = ImageVector.Builder(
            name = "PersonProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.11f, 25.72f)
                curveToRelative(-0.4f, -0.4f, -0.74f, -0.86f, -1.04f, -1.35f)
                curveToRelative(-0.65f, 0.08f, -1.34f, 0.13f, -2.07f, 0.13f)
                curveToRelative(-5.11f, 0f, -8.5f, -2.11f, -8.5f, -4.79f)
                verticalLineToRelative(-0.85f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                horizontalLineToRelative(8.62f)
                curveToRelative(0.24f, -0.54f, 0.53f, -1.04f, 0.88f, -1.5f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(2f, 23.43f, 6.21f, 26f, 12f, 26f)
                curveToRelative(1.1f, 0f, 2.14f, -0.1f, 3.11f, -0.28f)
                close()
                moveTo(18f, 8f)
                arcTo(6f, 6f, 0f, true, false, 6f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveTo(7.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                curveToRelative(0f, -1.11f, -0.36f, -2.14f, -0.97f, -2.97f)
                lineToRelative(-7f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 7.97f, -4.03f)
                close()
                moveToRelative(-9.03f, 2.97f)
                lineToRelative(7f, -7f)
                arcToRelative(5f, 5f, 0f, false, false, -7f, 7f)
                close()
            }
        }.build()
        return _PersonProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonProhibited28: ImageVector? = null
