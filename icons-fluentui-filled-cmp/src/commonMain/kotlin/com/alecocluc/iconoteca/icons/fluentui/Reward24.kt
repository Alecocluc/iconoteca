package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Reward24: ImageVector
    get() {
        if (_Reward24 != null) {
            return _Reward24!!
        }
        _Reward24 = ImageVector.Builder(
            name = "Reward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 2f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.04f)
                curveToRelative(0f, 1.03f, -0.57f, 1.97f, -1.48f, 2.44f)
                lineToRelative(-6.3f, 3.29f)
                arcToRelative(5f, 5f, 0f, true, true, -4.44f, 0f)
                lineToRelative(-6.3f, -3.3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 6.8f)
                verticalLineTo(3.75f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(12f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(4f, -10f)
                horizontalLineTo(8f)
                verticalLineToRelative(6.4f)
                lineToRelative(3.88f, 2.03f)
                curveToRelative(0.08f, 0.04f, 0.16f, 0.04f, 0.24f, 0f)
                lineTo(16f, 9.9f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _Reward24!!
    }

@Suppress("ObjectPropertyName")
private var _Reward24: ImageVector? = null
