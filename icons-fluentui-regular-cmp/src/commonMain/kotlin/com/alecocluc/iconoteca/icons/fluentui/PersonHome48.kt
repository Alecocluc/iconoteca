package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHome48: ImageVector
    get() {
        if (_PersonHome48 != null) {
            return _PersonHome48!!
        }
        _PersonHome48 = ImageVector.Builder(
            name = "PersonHome48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(33.05f, 24.72f)
                arcToRelative(3f, 3f, 0f, false, true, 3.9f, 0f)
                lineToRelative(8f, 6.85f)
                arcTo(3f, 3f, 0f, false, true, 46f, 33.85f)
                verticalLineTo(44f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(33.85f)
                arcToRelative(3f, 3f, 0f, false, true, 1.05f, -2.28f)
                lineToRelative(8f, -6.85f)
                close()
                moveToRelative(-9.3f, 5.34f)
                arcToRelative(5f, 5f, 0f, false, false, -0.46f, 0.44f)
                horizontalLineTo(12.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(33f)
                curveToRelative(0f, 2.74f, 1.36f, 4.8f, 3.72f, 6.25f)
                curveToRelative(2f, 1.2f, 4.69f, 1.95f, 7.78f, 2.18f)
                verticalLineToRelative(2.5f)
                curveToRelative(-3.45f, -0.22f, -6.62f, -1.05f, -9.08f, -2.55f)
                curveTo(9.94f, 39.57f, 8f, 36.76f, 8f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(8f, 29.9f, 9.9f, 28f, 12.25f, 28f)
                horizontalLineToRelative(13.9f)
                lineToRelative(-2.4f, 2.06f)
                close()
                moveTo(24f, 4f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                close()
            }
        }.build()
        return _PersonHome48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome48: ImageVector? = null
