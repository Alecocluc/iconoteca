package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicProhibited24: ImageVector
    get() {
        if (_MicProhibited24 != null) {
            return _MicProhibited24!!
        }
        _MicProhibited24 = ImageVector.Builder(
            name = "MicProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 6f)
                verticalLineToRelative(5.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.53f, 0.9f)
                curveToRelative(0.02f, -0.13f, 0.03f, -0.26f, 0.03f, -0.4f)
                verticalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.3f, 2.37f)
                curveToRelative(-0.28f, 0.5f, -0.49f, 1.05f, -0.63f, 1.63f)
                horizontalLineTo(11f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                close()
                moveToRelative(-4f, 11.5f)
                curveToRelative(0f, 1.1f, 0.27f, 2.13f, 0.75f, 3.03f)
                verticalLineToRelative(0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-2.37f)
                arcTo(6.75f, 6.75f, 0f, false, true, 4f, 12.48f)
                verticalLineToRelative(-0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(0.6f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.03f, 5.25f)
                horizontalLineTo(11f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                curveToRelative(0f, 0.83f, 0.26f, 1.6f, 0.7f, 2.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -6.25f, 3.3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.44f, 1.42f, 0.69f, 2.25f, 0.69f)
                close()
            }
        }.build()
        return _MicProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _MicProhibited24: ImageVector? = null
