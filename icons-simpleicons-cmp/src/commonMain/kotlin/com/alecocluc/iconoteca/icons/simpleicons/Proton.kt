package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Proton: ImageVector
    get() {
        if (_Proton != null) {
            return _Proton!!
        }
        _Proton = ImageVector.Builder(
            name = "Proton",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.474f, 17.75f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.401f)
                verticalLineToRelative(-5.979f)
                curveToRelative(0f, -0.582f, 0.232f, -1.14f, 0.645f, -1.551f)
                arcToRelative(2.204f, 2.204f, 0f, false, true, 1.556f, -0.643f)
                horizontalLineToRelative(4.513f)
                arcToRelative(7.955f, 7.955f, 0f, false, false, 5.612f, -2.318f)
                arcToRelative(7.907f, 7.907f, 0f, false, false, 2.325f, -5.595f)
                arcToRelative(7.91f, 7.91f, 0f, false, false, -2.325f, -5.596f)
                arcTo(7.958f, 7.958f, 0f, false, false, 13.587f, 0f)
                horizontalLineTo(2.474f)
                verticalLineToRelative(7.812f)
                horizontalLineToRelative(4.401f)
                verticalLineTo(4.129f)
                horizontalLineToRelative(6.416f)
                curveToRelative(0.995f, 0f, 1.951f, 0.394f, 2.656f, 1.097f)
                curveToRelative(0.704f, 0.7f, 1.1f, 1.653f, 1.101f, 2.646f)
                arcToRelative(3.742f, 3.742f, 0f, false, true, -1.101f, 2.648f)
                arcToRelative(3.766f, 3.766f, 0f, false, true, -2.656f, 1.097f)
                horizontalLineTo(8.627f)
                arcToRelative(6.158f, 6.158f, 0f, false, false, -4.352f, 1.795f)
                arcToRelative(6.133f, 6.133f, 0f, false, false, -1.801f, 4.338f)
                close()
            }
        }.build()
        return _Proton!!
    }

@Suppress("ObjectPropertyName")
private var _Proton: ImageVector? = null
