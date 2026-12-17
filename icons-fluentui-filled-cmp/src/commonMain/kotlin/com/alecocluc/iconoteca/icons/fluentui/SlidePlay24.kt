package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlidePlay24: ImageVector
    get() {
        if (_SlidePlay24 != null) {
            return _SlidePlay24!!
        }
        _SlidePlay24 = ImageVector.Builder(
            name = "SlidePlay24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 6.75f)
                verticalLineToRelative(6.06f)
                arcTo(6.5f, 6.5f, 0f, false, false, 11.5f, 20f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7f, 2f)
                curveToRelative(0f, 0.4f, 0.44f, 0.64f, 0.78f, 0.42f)
                lineToRelative(3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.84f)
                lineToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.78f, 0.42f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _SlidePlay24!!
    }

@Suppress("ObjectPropertyName")
private var _SlidePlay24: ImageVector? = null
