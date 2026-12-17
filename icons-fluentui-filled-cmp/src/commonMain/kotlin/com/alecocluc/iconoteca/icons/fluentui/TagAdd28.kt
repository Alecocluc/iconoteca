package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagAdd28: ImageVector
    get() {
        if (_TagAdd28 != null) {
            return _TagAdd28!!
        }
        _TagAdd28 = ImageVector.Builder(
            name = "TagAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.99f, 3.95f)
                curveToRelative(0.6f, -0.6f, 1.43f, -0.95f, 2.3f, -0.95f)
                horizontalLineToRelative(6.96f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 5.75f)
                verticalLineToRelative(6.96f)
                curveToRelative(0f, 0.54f, -0.13f, 1.06f, -0.38f, 1.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -10.35f, 10.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.07f, -0.42f)
                lineTo(3.74f, 17.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(9.25f, -9.25f)
                close()
                moveTo(19.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _TagAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _TagAdd28: ImageVector? = null
