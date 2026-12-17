package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rewind24: ImageVector
    get() {
        if (_Rewind24 != null) {
            return _Rewind24!!
        }
        _Rewind24 = ImageVector.Builder(
            name = "Rewind24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.47f, -1.14f)
                lineToRelative(-7.41f, 6.3f)
                curveToRelative(-0.82f, 0.7f, -0.82f, 1.97f, 0f, 2.67f)
                lineToRelative(7.4f, 6.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.48f, -1.13f)
                verticalLineToRelative(-4f)
                lineToRelative(6.03f, 5.14f)
                arcTo(1.5f, 1.5f, 0f, false, false, 21f, 18.5f)
                verticalLineToRelative(-13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.47f, -1.14f)
                lineTo(12.5f, 9.5f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(0f, 7.04f)
                verticalLineToRelative(-1.08f)
                lineToRelative(7f, -5.96f)
                verticalLineToRelative(13f)
                lineToRelative(-7f, -5.96f)
                close()
                moveToRelative(-8.9f, -0.73f)
                lineTo(11f, 5.5f)
                verticalLineTo(18.5f)
                lineToRelative(-7.4f, -6.31f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0f, -0.38f)
                close()
            }
        }.build()
        return _Rewind24!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind24: ImageVector? = null
