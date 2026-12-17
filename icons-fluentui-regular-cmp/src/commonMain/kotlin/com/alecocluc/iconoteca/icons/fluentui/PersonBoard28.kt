package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoard28: ImageVector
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
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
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
                moveTo(7f, 14.87f)
                curveTo(7f, 13.85f, 7.84f, 13f, 8.88f, 13f)
                horizontalLineToRelative(7.24f)
                curveToRelative(1.04f, 0f, 1.88f, 0.84f, 1.88f, 1.88f)
                curveToRelative(0f, 1.4f, -0.68f, 2.46f, -1.73f, 3.15f)
                arcToRelative(6.92f, 6.92f, 0f, false, true, -3.77f, 0.97f)
                curveToRelative(-1.4f, 0f, -2.75f, -0.3f, -3.77f, -0.97f)
                arcTo(3.66f, 3.66f, 0f, false, true, 7f, 14.87f)
                close()
                moveToRelative(1.88f, -0.37f)
                curveToRelative(-0.21f, 0f, -0.38f, 0.17f, -0.38f, 0.38f)
                curveToRelative(0f, 0.83f, 0.38f, 1.45f, 1.05f, 1.9f)
                curveToRelative(0.7f, 0.45f, 1.73f, 0.72f, 2.95f, 0.72f)
                curveToRelative(1.22f, 0f, 2.25f, -0.27f, 2.95f, -0.73f)
                arcToRelative(2.16f, 2.16f, 0f, false, false, 1.05f, -1.9f)
                curveToRelative(0f, -0.2f, -0.17f, -0.37f, -0.38f, -0.37f)
                horizontalLineTo(8.88f)
                close()
                moveTo(11f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(1.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _PersonBoard28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard28: ImageVector? = null
