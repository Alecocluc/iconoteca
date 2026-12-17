package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vault24: ImageVector
    get() {
        if (_Vault24 != null) {
            return _Vault24!!
        }
        _Vault24 = ImageVector.Builder(
            name = "Vault24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.58f, 13.52f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 0f, -3.04f)
                lineToRelative(1.2f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-1.2f, 1.2f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -3.04f, 0f)
                lineToRelative(-1.2f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.2f, 1.2f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 0f, 3.04f)
                lineToRelative(-1.2f, 1.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.2f, -1.2f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 3.04f, 0f)
                lineToRelative(1.2f, 1.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.2f, -1.2f)
                close()
                moveTo(14f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(6.5f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(-4.5f, 0f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22f, 7.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 20f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 16.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveTo(5.75f, 5.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _Vault24!!
    }

@Suppress("ObjectPropertyName")
private var _Vault24: ImageVector? = null
