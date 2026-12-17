package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookSearch24: ImageVector
    get() {
        if (_BookSearch24 != null) {
            return _BookSearch24!!
        }
        _BookSearch24 = ImageVector.Builder(
            name = "BookSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.82f, 11.8f)
                arcToRelative(3.72f, 3.72f, 0f, true, false, -1.02f, 1.02f)
                lineToRelative(2.47f, 2.47f)
                lineToRelative(0.07f, 0.06f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, 0.95f, -1.09f)
                lineToRelative(-2.47f, -2.46f)
                close()
                moveToRelative(-3.1f, -4.35f)
                arcToRelative(2.28f, 2.28f, 0f, true, true, 0f, 4.55f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, 0f, -4.55f)
                close()
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(14.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18f, 2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(19f, 18f)
                horizontalLineTo(5.5f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _BookSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _BookSearch24: ImageVector? = null
