package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenMicrophone48: ImageVector
    get() {
        if (_BookOpenMicrophone48 != null) {
            return _BookOpenMicrophone48!!
        }
        _BookOpenMicrophone48 = ImageVector.Builder(
            name = "BookOpenMicrophone48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44.25f, 33.25f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                arcToRelative(9f, 9f, 0f, false, true, -7.75f, 8.91f)
                verticalLineToRelative(1.34f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-1.34f)
                arcToRelative(9f, 9f, 0f, false, true, -7.75f, -8.91f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 13f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(20f, 8f)
                curveToRelative(1.58f, 0f, 3f, 0.66f, 4f, 1.72f)
                arcTo(5.49f, 5.49f, 0f, false, true, 28f, 8f)
                horizontalLineToRelative(13f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(20.26f)
                curveToRelative(-0.35f, 0.03f, -0.69f, 0.11f, -1f, 0.24f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.84f, -0.77f, -3.5f, -2f, -4.69f)
                verticalLineTo(11f)
                horizontalLineTo(28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(21f)
                curveToRelative(0f, 1.96f, 0.51f, 3.8f, 1.41f, 5.4f)
                arcTo(5.5f, 5.5f, 0f, false, true, 24f, 38.27f)
                arcTo(5.49f, 5.49f, 0f, false, true, 20f, 40f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(16.5f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                close()
                moveTo(7f, 37f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(26f)
                close()
            }
        }.build()
        return _BookOpenMicrophone48!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenMicrophone48: ImageVector? = null
