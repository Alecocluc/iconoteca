package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Voicemail16: ImageVector
    get() {
        if (_Voicemail16 != null) {
            return _Voicemail16!!
        }
        _Voicemail16 = ImageVector.Builder(
            name = "Voicemail16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.33f, 7f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -1.58f, -1f)
                horizontalLineToRelative(4.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -1.58f, 1f)
                horizontalLineTo(7.33f)
                close()
                moveTo(5f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
                moveTo(10.25f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(3.5f, 3f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineTo(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(3f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 11f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _Voicemail16!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail16: ImageVector? = null
