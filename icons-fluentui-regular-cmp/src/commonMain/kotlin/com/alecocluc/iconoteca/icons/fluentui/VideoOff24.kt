package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoOff24: ImageVector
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
                horizontalLineToRelative(7.5f)
                curveToRelative(1.4f, 0f, 2.6f, -0.89f, 3.05f, -2.14f)
                lineToRelative(4.92f, 4.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(14.5f, 15.56f)
                verticalLineToRelative(0.19f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(0.19f)
                lineToRelative(9.06f, 9.06f)
                close()
                moveToRelative(0f, -7.31f)
                verticalLineToRelative(3.07f)
                lineToRelative(1.5f, 1.5f)
                verticalLineToRelative(-2.44f)
                lineToRelative(4.11f, -2.83f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineToRelative(-1.54f, -1.06f)
                lineToRelative(2.44f, 2.44f)
                curveToRelative(0.57f, -0.28f, 1f, -0.85f, 1f, -1.58f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.44f)
                lineTo(16f, 8.56f)
                verticalLineToRelative(-0.31f)
                curveTo(16f, 6.45f, 14.54f, 5f, 12.75f, 5f)
                horizontalLineTo(8.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(3.07f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
            }
        }.build()
        return _VideoOff24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff24: ImageVector? = null
