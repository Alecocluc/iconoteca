package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonInfo16: ImageVector
    get() {
        if (_PersonInfo16 != null) {
            return _PersonInfo16!!
        }
        _PersonInfo16 = ImageVector.Builder(
            name = "PersonInfo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                curveToRelative(0f, 1.8f, 1.55f, 3.65f, 4.22f, 3.96f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.72f, -1.16f)
                curveTo(3.88f, 12.33f, 3f, 11.13f, 3f, 10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(7.75f, -5.75f)
                curveToRelative(0f, 0.29f, -0.04f, 0.56f, -0.12f, 0.82f)
                curveToRelative(-0.49f, 0.08f, -0.95f, 0.22f, -1.39f, 0.41f)
                arcTo(1.74f, 1.74f, 0f, false, false, 7f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0.4f, 3.45f)
                curveToRelative(-0.4f, 0.28f, -0.76f, 0.6f, -1.07f, 0.97f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.42f, -2.67f)
                close()
                moveToRelative(0.75f, 3.63f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.24f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
                moveToRelative(0f, 5.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
            }
        }.build()
        return _PersonInfo16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonInfo16: ImageVector? = null
