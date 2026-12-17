package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NotepadPerson32: ImageVector
    get() {
        if (_NotepadPerson32 != null) {
            return _NotepadPerson32!!
        }
        _NotepadPerson32 = ImageVector.Builder(
            name = "NotepadPerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.08f, 24f)
                curveToRelative(1.34f, 0f, 2.42f, 1.1f, 2.42f, 2.44f)
                curveToRelative(0f, 2.02f, -1.71f, 4.06f, -6f, 4.06f)
                reflectiveCurveToRelative(-6f, -2.03f, -6f, -4.06f)
                arcTo(2.43f, 2.43f, 0f, false, true, 20.92f, 24f)
                horizontalLineToRelative(7.16f)
                close()
                moveTo(21f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.75f)
                curveTo(25.55f, 4f, 27f, 5.46f, 27f, 7.25f)
                verticalLineToRelative(7.42f)
                arcToRelative(5f, 5f, 0f, false, false, -6.07f, 7.83f)
                horizontalLineToRelative(-0.01f)
                arcTo(3.93f, 3.93f, 0f, false, false, 17f, 26.44f)
                curveToRelative(0f, 0.88f, 0.23f, 1.77f, 0.71f, 2.56f)
                horizontalLineTo(8.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5f, 25.75f)
                verticalLineTo(7.25f)
                curveTo(5f, 5.45f, 6.46f, 4f, 8.25f, 4f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(3.5f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
                moveTo(11f, 20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _NotepadPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _NotepadPerson32: ImageVector? = null
