package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpenMicrophone32: ImageVector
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
                moveToRelative(-17f, -17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 16f, 5.67f)
                arcTo(4.5f, 4.5f, 0f, false, true, 19.5f, 4f)
                horizontalLineTo(28f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(13.55f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -1.5f, 0.16f)
                verticalLineTo(18.5f)
                curveToRelative(0f, -0.74f, -0.18f, -1.44f, -0.5f, -2.06f)
                verticalLineTo(6f)
                horizontalLineToRelative(-8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17f, 8.5f)
                verticalLineTo(20f)
                curveToRelative(-0.6f, 0.46f, -1f, 1.18f, -1f, 2f)
                curveToRelative(0f, 2.34f, 1f, 4.45f, 2.61f, 5.91f)
                arcTo(4.5f, 4.5f, 0f, false, true, 16f, 26.33f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 28f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8.5f)
                close()
                moveTo(4f, 26f)
                horizontalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 6f)
                horizontalLineTo(4f)
                verticalLineToRelative(20f)
                close()
                moveToRelative(20f, -10.5f)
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
