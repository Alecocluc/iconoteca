package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookCompass24: ImageVector
    get() {
        if (_BookCompass24 != null) {
            return _BookCompass24!!
        }
        _BookCompass24 = ImageVector.Builder(
            name = "BookCompass24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.6f)
                arcTo(2.75f, 2.75f, 0f, false, false, 10.35f, 12f)
                lineToRelative(-1.3f, 3.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.56f)
                lineToRelative(1.23f, -3.09f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, 1.14f, 0f)
                lineToRelative(1.23f, 3.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.56f)
                lineTo(14.15f, 12f)
                arcTo(2.74f, 2.74f, 0f, false, false, 13f, 7.35f)
                verticalLineToRelative(-1.6f)
                close()
                moveTo(11f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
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
        return _BookCompass24!!
    }

@Suppress("ObjectPropertyName")
private var _BookCompass24: ImageVector? = null
