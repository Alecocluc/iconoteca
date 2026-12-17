package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tabs: ImageVector
    get() {
        if (_Tabs != null) {
            return _Tabs!!
        }
        _Tabs = ImageVector.Builder(
            name = "Tabs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.75f, 166.28f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                lineToRelative(0f, 0f)
                lineTo(231.46f, 92f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, -13.41f, -10f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(10.05f)
                arcTo(2f, 2f, 0f, false, true, 220f, 95.42f)
                lineToRelative(20f, 66.58f)
                horizontalLineTo(204.46f)
                lineToRelative(-21f, -70f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, -13.41f, -10f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(10.05f)
                arcTo(2f, 2f, 0f, false, true, 172f, 95.42f)
                lineToRelative(20f, 66.58f)
                horizontalLineTo(156.46f)
                lineToRelative(-21f, -70f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, -13.41f, -10f)
                horizontalLineTo(38f)
                arcTo(13.91f, 13.91f, 0f, false, false, 24.54f, 92f)
                lineTo(2.28f, 166.2f)
                lineToRelative(0f, 0.05f)
                verticalLineToRelative(0f)
                lineToRelative(0f, 0.15f)
                arcToRelative(2.79f, 2.79f, 0f, false, false, -0.1f, 0.39f)
                arcToRelative(0.11f, 0.11f, 0f, false, false, 0f, 0.05f)
                arcTo(6f, 6f, 0f, false, false, 8f, 174f)
                horizontalLineTo(248f)
                arcToRelative(6f, 6f, 0f, false, false, 5.75f, -7.72f)
                close()
                moveTo(36f, 95.42f)
                arcTo(2f, 2f, 0f, false, true, 38f, 94f)
                horizontalLineToRelative(84.1f)
                arcTo(2f, 2f, 0f, false, true, 124f, 95.43f)
                lineToRelative(20f, 66.57f)
                horizontalLineTo(16.06f)
                close()
            }
        }.build()
        return _Tabs!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs: ImageVector? = null
