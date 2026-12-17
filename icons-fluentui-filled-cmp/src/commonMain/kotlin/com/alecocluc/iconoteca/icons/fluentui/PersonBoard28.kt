package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoard28: ImageVector
    get() {
        if (_PersonBoard28 != null) {
            return _PersonBoard28!!
        }
        _PersonBoard28 = ImageVector.Builder(
            name = "PersonBoard28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 22f)
                horizontalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22f, 18.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(2.13f, 11f)
                horizontalLineToRelative(7.24f)
                curveToRelative(1.04f, 0f, 1.88f, 0.77f, 1.88f, 1.72f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, -1.73f, 2.89f)
                curveToRelative(-1.02f, 0.61f, -2.36f, 0.89f, -3.77f, 0.89f)
                curveToRelative(-1.4f, 0f, -2.75f, -0.28f, -3.77f, -0.9f)
                arcTo(3.3f, 3.3f, 0f, false, true, 7f, 15.73f)
                curveToRelative(0f, -0.95f, 0.84f, -1.72f, 1.88f, -1.72f)
                close()
                moveToRelative(6.62f, -5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveTo(9.25f, 24.5f)
                curveToRelative(-1.24f, 0f, -2.34f, -0.6f, -3.02f, -1.53f)
                curveToRelative(0.17f, 0.02f, 0.34f, 0.03f, 0.52f, 0.03f)
                horizontalLineToRelative(12f)
                curveTo(21.1f, 23f, 23f, 21.1f, 23f, 18.75f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.18f, 0f, -0.35f, -0.03f, -0.52f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 1.53f, 3.02f)
                verticalLineToRelative(9.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, -5.75f, 5.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _PersonBoard28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard28: ImageVector? = null
