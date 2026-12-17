package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonVoice24: ImageVector
    get() {
        if (_PersonVoice24 != null) {
            return _PersonVoice24!!
        }
        _PersonVoice24 = ImageVector.Builder(
            name = "PersonVoice24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.4f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.01f, 0.3f)
                arcToRelative(12.94f, 12.94f, 0f, false, true, 0f, 12.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.32f, -0.72f)
                arcToRelative(11.45f, 11.45f, 0f, false, false, 0f, -11.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.3f, -1.01f)
                close()
                moveToRelative(-3.11f, 2.6f)
                curveToRelative(0.38f, -0.17f, 0.82f, 0f, 0.99f, 0.38f)
                arcToRelative(8.97f, 8.97f, 0f, false, true, 0f, 7.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, -0.6f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, 0f, -5.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.39f, -0.99f)
                close()
                moveTo(18f, 16.24f)
                curveTo(18f, 15f, 17f, 14f, 15.75f, 14f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(4.47f, 21.1f, 6.85f, 22f, 10f, 22f)
                curveToRelative(3.15f, 0f, 5.53f, -0.9f, 7.1f, -2.74f)
                curveToRelative(0.58f, -0.68f, 0.9f, -1.54f, 0.9f, -2.44f)
                verticalLineToRelative(-0.57f)
                close()
                moveTo(4.25f, 15.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.57f)
                curveToRelative(0f, 0.54f, -0.19f, 1.06f, -0.54f, 1.47f)
                curveToRelative(-1.25f, 1.46f, -3.22f, 2.21f, -5.96f, 2.21f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.41f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(15f, 7f)
                arcTo(5f, 5f, 0f, true, false, 5f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6.5f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
            }
        }.build()
        return _PersonVoice24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonVoice24: ImageVector? = null
