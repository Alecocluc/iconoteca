package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeMoney24: ImageVector
    get() {
        if (_HomeMoney24 != null) {
            return _HomeMoney24!!
        }
        _HomeMoney24 = ImageVector.Builder(
            name = "HomeMoney24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 15f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8f)
                close()
                moveTo(10.55f, 2.53f)
                curveToRelative(0.84f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(6.75f, 5.7f)
                curveToRelative(0.5f, 0.43f, 0.8f, 1.05f, 0.8f, 1.72f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.5f, -0.05f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9.95f)
                curveToRelative(0f, -0.22f, -0.1f, -0.43f, -0.27f, -0.58f)
                lineToRelative(-6.75f, -5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-6.75f, 5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, 0.58f)
                verticalLineToRelative(8.8f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineToRelative(-4.8f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineToRelative(-8.8f)
                curveToRelative(0f, -0.67f, 0.3f, -1.3f, 0.8f, -1.72f)
                lineToRelative(6.75f, -5.7f)
                close()
                moveTo(12f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(9f, -1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-4.5f, -2.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveTo(13f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _HomeMoney24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMoney24: ImageVector? = null
