package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenMicrophone32: ImageVector
    get() {
        if (_BookOpenMicrophone32 != null) {
            return _BookOpenMicrophone32!!
        }
        _BookOpenMicrophone32 = ImageVector.Builder(
            name = "BookOpenMicrophone32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.5f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -5.5f, 6.42f)
                verticalLineToRelative(1.08f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1.08f)
                arcTo(6.5f, 6.5f, 0f, false, true, 17.5f, 22f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(12.25f, 4f)
                curveToRelative(1.52f, 0f, 2.88f, 0.72f, 3.75f, 1.83f)
                arcTo(4.74f, 4.74f, 0f, false, true, 19.75f, 4f)
                horizontalLineToRelative(8f)
                curveTo(28.99f, 4f, 30f, 5f, 30f, 6.25f)
                verticalLineToRelative(13.3f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -1.5f, 0.16f)
                verticalLineTo(18.5f)
                curveToRelative(0f, -1.07f, -0.37f, -2.06f, -1f, -2.83f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-7.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(10.96f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16f, 22f)
                curveToRelative(0f, 2.3f, 0.98f, 4.38f, 2.54f, 5.84f)
                arcTo(4.75f, 4.75f, 0f, false, true, 16f, 26.17f)
                arcTo(4.74f, 4.74f, 0f, false, true, 12.25f, 28f)
                horizontalLineToRelative(-8f)
                curveTo(3.01f, 28f, 2f, 27f, 2f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(8f)
                close()
                moveTo(4.5f, 25.5f)
                horizontalLineToRelative(7.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(19f)
                close()
                moveToRelative(19.5f, -10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineTo(22f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
            }
        }.build()
        return _BookOpenMicrophone32!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenMicrophone32: ImageVector? = null
