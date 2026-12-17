package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoOff24: ImageVector
    get() {
        if (_VideoOff24 != null) {
            return _VideoOff24!!
        }
        _VideoOff24 = ImageVector.Builder(
            name = "VideoOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(4.14f, 5.2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineToRelative(7.5f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.7f, 0f, 3.09f, -1.3f, 3.24f, -2.95f)
                lineToRelative(5.73f, 5.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(16f, 12.82f)
                lineToRelative(5f, 5f)
                curveToRelative(0.58f, -0.27f, 1f, -0.84f, 1f, -1.57f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.74f, -1.44f)
                lineTo(16f, 8.56f)
                verticalLineToRelative(4.26f)
                close()
                moveTo(8.18f, 5f)
                lineTo(15f, 11.82f)
                verticalLineTo(8.25f)
                curveTo(15f, 6.45f, 13.54f, 5f, 11.75f, 5f)
                horizontalLineTo(8.18f)
                close()
            }
        }.build()
        return _VideoOff24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff24: ImageVector? = null
