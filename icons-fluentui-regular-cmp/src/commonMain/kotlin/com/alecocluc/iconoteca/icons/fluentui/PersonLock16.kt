package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonLock16: ImageVector
    get() {
        if (_PersonLock16 != null) {
            return _PersonLock16!!
        }
        _PersonLock16 = ImageVector.Builder(
            name = "PersonLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 14f)
                verticalLineToRelative(-1f)
                curveToRelative(-2.57f, 0f, -4f, -1.56f, -4f, -3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3.72f)
                curveToRelative(0.26f, -0.48f, 0.72f, -0.85f, 1.28f, -0.96f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                close()
                moveToRelative(2.75f, -9.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                close()
                moveToRelative(-4.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveTo(9.5f, 8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.63f)
                curveTo(8.4f, 9f, 8f, 9.4f, 8f, 9.9f)
                verticalLineToRelative(4.2f)
                curveToRelative(0f, 0.5f, 0.4f, 0.9f, 0.88f, 0.9f)
                horizontalLineToRelative(5.24f)
                curveToRelative(0.49f, 0f, 0.88f, -0.4f, 0.88f, -0.9f)
                verticalLineTo(9.9f)
                curveToRelative(0f, -0.5f, -0.4f, -0.9f, -0.88f, -0.9f)
                horizontalLineToRelative(-0.62f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _PersonLock16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLock16: ImageVector? = null
