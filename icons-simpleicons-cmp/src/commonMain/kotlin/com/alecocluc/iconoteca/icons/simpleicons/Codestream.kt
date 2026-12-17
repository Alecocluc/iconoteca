package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codestream: ImageVector
    get() {
        if (_Codestream != null) {
            return _Codestream!!
        }
        _Codestream = ImageVector.Builder(
            name = "Codestream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5408f, 18.2457f)
                arcToRelative(6.4596f, 6.4596f, 0f, false, true, 0f, -12.5804f)
                verticalLineTo(1.2199f)
                arcTo(0.4315f, 0.4315f, 0f, false, false, 9.795f, 0.9261f)
                lineToRelative(-9.36f, 9.9713f)
                arcToRelative(1.61f, 1.61f, 0f, false, false, 0f, 2.2011f)
                lineToRelative(9.36f, 9.9754f)
                arcToRelative(0.4315f, 0.4315f, 0f, false, false, 0.7463f, -0.2954f)
                close()
                moveToRelative(2.9184f, 0f)
                arcToRelative(6.4596f, 6.4596f, 0f, false, false, 0f, -12.5804f)
                verticalLineTo(1.2199f)
                arcToRelative(0.4315f, 0.4315f, 0f, false, true, 0.7463f, -0.2938f)
                lineToRelative(9.3596f, 9.9713f)
                arcToRelative(1.61f, 1.61f, 0f, false, true, 0f, 2.2011f)
                lineToRelative(-9.3596f, 9.9754f)
                arcToRelative(0.4315f, 0.4315f, 0f, false, true, -0.7463f, -0.2954f)
                close()
                moveToRelative(2.2636f, -6.2902f)
                arcToRelative(3.7276f, 3.7307f, 0f, false, true, -3.7277f, 3.7307f)
                arcToRelative(3.7276f, 3.7307f, 0f, false, true, -3.7276f, -3.7307f)
                arcToRelative(3.7276f, 3.7307f, 0f, false, true, 3.7276f, -3.7307f)
                arcToRelative(3.7276f, 3.7307f, 0f, false, true, 3.7277f, 3.7307f)
                close()
            }
        }.build()
        return _Codestream!!
    }

@Suppress("ObjectPropertyName")
private var _Codestream: ImageVector? = null
